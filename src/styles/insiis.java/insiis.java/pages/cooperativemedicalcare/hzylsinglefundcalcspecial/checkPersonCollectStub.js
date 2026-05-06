//ODA Generated JavaScript Stub for HZYLSingleFundCalcSpecialVS.java.checkPersonCollect
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonCollectStub.js"></script>
function checkPersonCollect(aac001,nd,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.nd = nd;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/hzylsinglefundcalcspecial/CheckPersonCollectAction.do?method=checkPersonCollect',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

