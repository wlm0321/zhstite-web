//ODA Generated JavaScript Stub for InquiryExpenseVS.java.getPersonInquiryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInquiryInfoStub.js"></script>
function getPersonInquiryInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/inquiryexpense/GetPersonInquiryInfoAction.do?method=getPersonInquiryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

