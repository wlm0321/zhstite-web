//ODA Generated JavaScript Stub for InjuryRegAlterVS.java.selectTime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectTimeStub.js"></script>
function selectTime(aaz127,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryregalter/SelectTimeAction.do?method=selectTime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

