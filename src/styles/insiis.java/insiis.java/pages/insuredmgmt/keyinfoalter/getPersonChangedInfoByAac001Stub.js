//ODA Generated JavaScript Stub for KeyInfoAlterFirstAuditVS.java.getPersonChangedInfoByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonChangedInfoByAac001Stub.js"></script>
function getPersonChangedInfoByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/keyinfoalter/GetPersonChangedInfoByAac001Action.do?method=getPersonChangedInfoByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

