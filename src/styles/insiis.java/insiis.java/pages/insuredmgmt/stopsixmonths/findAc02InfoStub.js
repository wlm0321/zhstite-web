//ODA Generated JavaScript Stub for InsureAlertTimeVS.java.findAc02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAc02InfoStub.js"></script>
function findAc02Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/stopsixmonths/FindAc02InfoAction.do?method=findAc02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

