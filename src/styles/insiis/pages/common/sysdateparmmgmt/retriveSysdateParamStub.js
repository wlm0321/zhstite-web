//ODA Generated JavaScript Stub for SysdateParammgmtVS.java.retriveSysdateParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveSysdateParamStub.js"></script>
function retriveSysdateParam(nd,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.nd = nd;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/sysdateparmmgmt/RetriveSysdateParamAction.do?method=retriveSysdateParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

