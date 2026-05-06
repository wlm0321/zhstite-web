//ODA Generated JavaScript Stub for InsuresynthesizeTownsVS.java.checkaaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkaaz001Stub.js"></script>
function checkaaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/Checkaaz001Action.do?method=checkaaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

