//ODA Generated JavaScript Stub for ZbTurnsJbVS.java.getAc70Bass
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAc70BassStub.js"></script>
function getAc70Bass(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/zbturnsjb/GetAc70BassAction.do?method=getAc70Bass',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

