//ODA Generated JavaScript Stub for InformationTableUpVS.java.seleInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleInfo2Stub.js"></script>
function seleInfo2(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/SeleInfo2Action.do?method=seleInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

