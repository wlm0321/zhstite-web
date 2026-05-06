//ODA Generated JavaScript Stub for OldTransoutInfoExportVS.java.getPersonTransInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonTransInfoStub.js"></script>
function getPersonTransInfo(aac001,ptt001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ptt001 = ptt001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldtransoutinfoexport/GetPersonTransInfoAction.do?method=getPersonTransInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

