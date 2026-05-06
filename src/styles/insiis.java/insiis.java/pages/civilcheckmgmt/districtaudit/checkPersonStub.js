//ODA Generated JavaScript Stub for DistrictAuditVS.java.checkPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStub.js"></script>
function checkPerson(hkc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/districtaudit/CheckPersonAction.do?method=checkPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


