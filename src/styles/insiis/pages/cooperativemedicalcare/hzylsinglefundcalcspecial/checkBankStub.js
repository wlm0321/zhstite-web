//ODA Generated JavaScript Stub for HZYLSingleFundCalcSpecialVS.java.checkBank
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBankStub.js"></script>
function checkBank(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/hzylsinglefundcalcspecial/CheckBankAction.do?method=checkBank',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

