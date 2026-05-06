//ODA Generated JavaScript Stub for TaxInterface4205SingleVS.java.queryDb03
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryDb03Stub.js"></script>
function queryDb03(aae002,aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/taxinterface4205single/QueryDb03Action.do?method=queryDb03',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

