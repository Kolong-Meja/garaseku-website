package com.faisalrmdhn.GaraseKu.util;

import java.lang.reflect.Member;
import java.util.EnumSet;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;
import org.hibernate.generator.GeneratorCreationContext;

public class UlidIdentifierGenerator implements BeforeExecutionGenerator {
  private final IdGenerator idGenerator;

  public UlidIdentifierGenerator(Ulid config, Member member, GeneratorCreationContext context) {
    this.idGenerator = new UlidGenerator();
  }

  @Override
  public Object generate(SharedSessionContractImplementor session, Object owner, Object currentValue,
      EventType eventType) {
    return currentValue != null
        ? currentValue
        : idGenerator.generate();
  }

  @Override
  public EnumSet<EventType> getEventTypes() {
    return EventTypeSets.INSERT_ONLY;
  }
}
