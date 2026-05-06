//ODA Generated JavaScript Stub for AloneInjuryBatchVS.java.findOrgInsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInsInfoStub.js"></script>
function findOrgInsInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/aloneinjurybatch/FindOrgInsInfoAction.do?method=findOrgInsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

