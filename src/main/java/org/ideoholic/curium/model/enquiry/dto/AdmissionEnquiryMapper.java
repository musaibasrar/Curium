package org.ideoholic.curium.model.enquiry.dto;

import org.ideoholic.curium.util.DateUtil;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * https://mapstruct.org/
 * https://marketplace.eclipse.org/content/mapstruct-eclipse-plugin
 * https://mapstruct.org/documentation/ide-support/
 * https://stackoverflow.com/questions/45518161/how-to-get-eclipse-to-generate-mapstruct-mappers-using-gradle
 * @author Ideoholic
 *
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, nullValueCheckStrategy=NullValueCheckStrategy.ALWAYS, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE, imports = DateUtil.class)
public interface AdmissionEnquiryMapper {
    AdmissionEnquiryMapper INSTANCE = Mappers.getMapper(AdmissionEnquiryMapper.class);

    @Mapping(target = "dateofbirth", expression = "java(DateUtil.dateParserddMMYYYY(admissionEnquiry.getDateofbirth()))")
    AdmissionEnquiryDto mapAdmissionEnquiryDto(AdmissionEnquiry admissionEnquiry);
    
    @Mapping(target = "dateofbirth", expression = "java(DateUtil.indiandateParser(admissionEnquiryDto.getDateofbirth()))")
    AdmissionEnquiry mapAdmissionEnquiry(AdmissionEnquiryDto admissionEnquiryDto);
}
