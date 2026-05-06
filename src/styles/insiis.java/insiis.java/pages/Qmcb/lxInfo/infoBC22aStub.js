//ODA Generated JavaScript Stub for LxInfoSelectVS.java.infoBC22a
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoBC22aStub.js"></script>
function infoBC22a(aac002,hskw,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  ODA_TRANSMIT_OBJECT.hskw = hskw;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/InfoBC22aAction.do?method=infoBC22a',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

