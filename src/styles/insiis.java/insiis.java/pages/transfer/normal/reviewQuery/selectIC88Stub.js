//ODA Generated JavaScript Stub for reviewQueryVS.java.selectIC88
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectIC88Stub.js"></script>
function selectIC88(str1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str1 = str1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/reviewQuery/SelectIC88Action.do?method=selectIC88',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

