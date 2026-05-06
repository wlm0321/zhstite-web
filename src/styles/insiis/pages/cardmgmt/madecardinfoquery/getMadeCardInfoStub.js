//ODA Generated JavaScript Stub for MadeCardInfoQueryVS.java.getMadeCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMadeCardInfoStub.js"></script>
function getMadeCardInfo(eab001,aae135,eac052,eac116,flag1,flag2,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.eac052 = eac052;
  ODA_TRANSMIT_OBJECT.eac116 = eac116;
  ODA_TRANSMIT_OBJECT.flag1 = flag1;
  ODA_TRANSMIT_OBJECT.flag2 = flag2;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/madecardinfoquery/GetMadeCardInfoAction.do?method=getMadeCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

