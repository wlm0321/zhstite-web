//ODA Generated JavaScript Stub for DelaypaymentJBYLVS.java.getAaz001JBYLAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz001JBYLAac001Stub.js"></script>
function getAaz001JBYLAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/delaypaymentJBYL/GetAaz001JBYLAac001Action.do?method=getAaz001JBYLAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

