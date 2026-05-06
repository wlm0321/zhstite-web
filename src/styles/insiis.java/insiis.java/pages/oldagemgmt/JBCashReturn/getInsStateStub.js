//ODA Generated JavaScript Stub for JBCashReturnVS.java.getInsState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsStateStub.js"></script>
function getInsState(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/JBCashReturn/GetInsStateAction.do?method=getInsState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

