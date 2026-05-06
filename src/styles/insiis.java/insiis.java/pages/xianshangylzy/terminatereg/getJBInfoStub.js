//ODA Generated JavaScript Stub for EndInsureVS.java.getJBInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJBInfoStub.js"></script>
function getJBInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetJBInfoAction.do?method=getJBInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

