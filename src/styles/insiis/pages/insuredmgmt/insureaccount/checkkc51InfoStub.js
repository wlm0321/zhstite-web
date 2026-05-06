//ODA Generated JavaScript Stub for InsureAccountVS.java.checkkc51Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkkc51InfoStub.js"></script>
function checkkc51Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insureaccount/Checkkc51InfoAction.do?method=checkkc51Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

