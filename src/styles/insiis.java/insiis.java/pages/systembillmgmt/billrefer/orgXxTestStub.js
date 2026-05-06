//ODA Generated JavaScript Stub for BillReferVS.java.orgXxTest
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="orgXxTestStub.js"></script>
function orgXxTest(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/OrgXxTestAction.do?method=orgXxTest',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

