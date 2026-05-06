//ODA Generated JavaScript Stub for LxInfoSelectVS.java.selectAll
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectAllStub.js"></script>
function selectAll(aac147,hskw,lxlx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac147 = aac147;
  ODA_TRANSMIT_OBJECT.hskw = hskw;
  ODA_TRANSMIT_OBJECT.lxlx = lxlx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/SelectAllAction.do?method=selectAll',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

