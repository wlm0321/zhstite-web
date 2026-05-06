//ODA Generated JavaScript Stub for InsuresynthesizeTownsVS.java.checkPersonInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsureInfoStub.js"></script>
function checkPersonInsureInfo(ac01Data,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/CheckPersonInsureInfoAction.do?method=checkPersonInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

