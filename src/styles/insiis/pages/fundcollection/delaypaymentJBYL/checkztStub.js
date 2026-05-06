//ODA Generated JavaScript Stub for DelaypaymentJBYLVS.java.checkzt
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkztStub.js"></script>
function checkzt(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/delaypaymentJBYL/CheckztAction.do?method=checkzt',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

