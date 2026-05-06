//ODA Generated JavaScript Stub for LandtransBatchInsureVS.java.checkPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInfoStub.js"></script>
function checkPersonInfo(personinfo,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.personinfo = personinfo;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransbatchinsure/CheckPersonInfoAction.do?method=checkPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

