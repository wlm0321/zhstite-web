//ODA Generated JavaScript Stub for RegisterVS.java.linkageArea
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="linkageAreaStub.js"></script>
function linkageArea(type,aaa102,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.type = type;
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/resourcesregister/LinkageAreaAction.do?method=linkageArea',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

