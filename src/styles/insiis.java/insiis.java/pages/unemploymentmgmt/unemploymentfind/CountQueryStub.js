//ODA Generated JavaScript Stub for UnemploymentFindVS.java.CountQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="CountQueryStub.js"></script>
function CountQuery(aae002,eab036,aac001,eae007,eae008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eab036 = eab036;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.eae008 = eae008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentfind/CountQueryAction.do?method=CountQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

