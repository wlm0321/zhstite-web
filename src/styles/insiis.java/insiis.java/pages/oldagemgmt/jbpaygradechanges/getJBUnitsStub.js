//ODA Generated JavaScript Stub for JBpaygradechangesVS.java.getJBUnits
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJBUnitsStub.js"></script>
function getJBUnits(aaz001,eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbpaygradechanges/GetJBUnitsAction.do?method=getJBUnits',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

