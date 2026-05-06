//ODA Generated JavaScript Stub for jbJobsecurityTransferVS.java.checkAc69
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAc69Stub.js"></script>
function checkAc69(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbJobsecuritytransfer/CheckAc69Action.do?method=checkAc69',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

