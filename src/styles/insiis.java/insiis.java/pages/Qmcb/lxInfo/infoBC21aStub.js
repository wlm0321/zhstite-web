//ODA Generated JavaScript Stub for LxInfoSelectVS.java.infoBC21a
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoBC21aStub.js"></script>
function infoBC21a(aac002,hskw,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  ODA_TRANSMIT_OBJECT.hskw = hskw;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/InfoBC21aAction.do?method=infoBC21a',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

