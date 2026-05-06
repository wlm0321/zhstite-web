//ODA Generated JavaScript Stub for InsuresynthesizeTownsVS.java.getPersonInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
function getPersonInfoByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/GetPersonInfoByAaz001Action.do?method=getPersonInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

