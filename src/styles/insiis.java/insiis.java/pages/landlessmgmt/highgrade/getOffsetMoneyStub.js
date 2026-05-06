//ODA Generated JavaScript Stub for InsuredRegisterVS.java.getOffsetMoney
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOffsetMoneyStub.js"></script>
function getOffsetMoney(aac001,aaz001,aic020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aic020 = aic020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/highgrade/GetOffsetMoneyAction.do?method=getOffsetMoney',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

