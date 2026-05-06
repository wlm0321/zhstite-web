//ODA Generated JavaScript Stub for MarginDeferredApplyVS.java.getMargin
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMarginStub.js"></script>
function getMargin(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/margindeferredapply/GetMarginAction.do?method=getMargin',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

