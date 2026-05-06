//ODA Generated JavaScript Stub for transferApplyVS.java.selectIC87
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectIC87Stub.js"></script>
function selectIC87(str1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str1 = str1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/transferApply/SelectIC87Action.do?method=selectIC87',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

