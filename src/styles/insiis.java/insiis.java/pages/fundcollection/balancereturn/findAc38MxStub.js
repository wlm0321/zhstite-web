//ODA Generated JavaScript Stub for BalancereturenVS.java.findAc38Mx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAc38MxStub.js"></script>
function findAc38Mx(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/fundback/FindAc38MxAction.do?method=findAc38Mx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

