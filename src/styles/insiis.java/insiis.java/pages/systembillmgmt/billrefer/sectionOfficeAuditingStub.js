//ODA Generated JavaScript Stub for BillReferVS.java.sectionOfficeAuditing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sectionOfficeAuditingStub.js"></script>
function sectionOfficeAuditing(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/SectionOfficeAuditingAction.do?method=sectionOfficeAuditing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

