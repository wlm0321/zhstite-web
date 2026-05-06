//ODA Generated JavaScript Stub for CivilStandardUpdateVS.java.getStandard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getStandardStub.js"></script>
function getStandard(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/civilstandardupdate/GetStandardAction.do?method=getStandard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

