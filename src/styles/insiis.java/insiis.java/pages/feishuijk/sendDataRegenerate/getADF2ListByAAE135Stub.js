//ODA Generated JavaScript Stub for SendDataRegenerateVS.java.getADF2ListByAAE135
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getADF2ListByAAE135Stub.js"></script>
function getADF2ListByAAE135(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetADF2ListByAAE135Action.do?method=getADF2ListByAAE135',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

