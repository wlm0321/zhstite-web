//ODA Generated JavaScript Stub for JuBaoDeferredcontrApplyVS.java.queryCollectInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryCollectInfo2Stub.js"></script>
function queryCollectInfo2(aac001,aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaodeferredcontrapply/QueryCollectInfo2Action.do?method=queryCollectInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

