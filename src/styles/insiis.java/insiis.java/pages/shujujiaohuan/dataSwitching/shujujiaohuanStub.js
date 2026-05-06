//ODA Generated JavaScript Stub for ShujujiaohuanVS.java.shujujiaohuan
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="shujujiaohuanStub.js"></script>
function shujujiaohuan(aab301,aab302,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  ODA_TRANSMIT_OBJECT.aab302 = aab302;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/business/shujujiaohuan/ShujujiaohuanAction.do?method=shujujiaohuan',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

