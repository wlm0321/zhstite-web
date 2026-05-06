//ODA Generated JavaScript Stub for adisVS.java.query1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="query1Stub.js"></script>
function query1(eaz134,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz134 = eaz134;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/adis/Query1Action.do?method=query1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

