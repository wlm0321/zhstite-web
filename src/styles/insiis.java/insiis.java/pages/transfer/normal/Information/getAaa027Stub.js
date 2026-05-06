//ODA Generated JavaScript Stub for InformationComfirmVS.java.getAaa027
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaa027Stub.js"></script>
function getAaa027(aaa027,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa027 = aaa027;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/GetAaa027Action.do?method=getAaa027',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

