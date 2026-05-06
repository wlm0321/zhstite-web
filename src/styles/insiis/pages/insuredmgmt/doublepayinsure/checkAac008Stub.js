//ODA Generated JavaScript Stub for PayRecoverVS.java.checkAac008
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac008Stub.js"></script>
function checkAac008(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/doublepayinsure/CheckAac008Action.do?method=checkAac008',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

