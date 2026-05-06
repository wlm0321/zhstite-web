//ODA Generated JavaScript Stub for jbJobsecurityTransferVS.java.jbcheckpeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="jbcheckpeopleStub.js"></script>
function jbcheckpeople(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbJobsecuritytransfer/JbcheckpeopleAction.do?method=jbcheckpeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

