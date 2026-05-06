//ODA Generated JavaScript Stub for jbJobsecurityTransferVS.java.findpeople
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findpeopleStub.js"></script>
function findpeople(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbJobsecuritytransfer/FindpeopleAction.do?method=findpeople',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

