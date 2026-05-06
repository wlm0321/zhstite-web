//ODA Generated JavaScript Stub for CooperativeMedFundCalcVS.java.getMoneyByAaz289
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMoneyByAaz289Stub.js"></script>
function getMoneyByAaz289(aaz289,nd,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  ODA_TRANSMIT_OBJECT.nd = nd;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/cooperativemedfundcalc/GetMoneyByAaz289Action.do?method=getMoneyByAaz289',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

