//ODA Generated JavaScript Stub for PersonKeyInfoChangeVS.java.getPersonChangedByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonChangedByAac001Stub.js"></script>
function getPersonChangedByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personkeyinfochange/GetPersonChangedByAac001Action.do?method=getPersonChangedByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

