//ODA Generated JavaScript Stub for MedTransoutApply_xsVS.java.getzy7104
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getzy7104Stub.js"></script>
function getzy7104(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/medtransoutapply/Getzy7104Action.do?method=getzy7104',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

