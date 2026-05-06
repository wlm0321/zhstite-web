//ODA Generated JavaScript Stub for AlertRetireVS.java.getAgeYlst
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAgeYlstStub.js"></script>
function getAgeYlst(aac001,ylst,ylst_1,yl15,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ylst = ylst;
  ODA_TRANSMIT_OBJECT.ylst_1 = ylst_1;
  ODA_TRANSMIT_OBJECT.yl15 = yl15;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/GetAgeYlstAction.do?method=getAgeYlst',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

