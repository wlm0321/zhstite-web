//ODA Generated JavaScript Stub for FinancedDealWithVS.java.findAc38Data
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAc38DataStub.js"></script>
function findAc38Data(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/financedealwith/FindAc38DataAction.do?method=findAc38Data',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

