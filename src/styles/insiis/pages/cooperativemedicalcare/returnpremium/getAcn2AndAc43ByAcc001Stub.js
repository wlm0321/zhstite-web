//ODA Generated JavaScript Stub for ReturnPremiumVS.java.getAcn2AndAc43ByAcc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAcn2AndAc43ByAcc001Stub.js"></script>
function getAcn2AndAc43ByAcc001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/returnpremium/GetAcn2AndAc43ByAcc001Action.do?method=getAcn2AndAc43ByAcc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

