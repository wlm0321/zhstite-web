//ODA Generated JavaScript Stub for PersonBatchInsureVS.java.findOrgInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInsureInfoStub.js"></script>
function findOrgInsureInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsure/FindOrgInsureInfoAction.do?method=findOrgInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

