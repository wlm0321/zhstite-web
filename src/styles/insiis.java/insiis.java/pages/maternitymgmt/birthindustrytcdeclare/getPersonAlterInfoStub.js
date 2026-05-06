//ODA Generated JavaScript Stub for birthindustrytcdeclareVS.java.getPersonAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonAlterInfoStub.js"></script>
function getPersonAlterInfo(aae036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae036 = aae036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/birthindustrytcdeclare/GetPersonAlterInfoAction.do?method=getPersonAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

