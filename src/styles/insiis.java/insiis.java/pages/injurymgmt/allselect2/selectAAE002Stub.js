//ODA Generated JavaScript Stub for AllInjurySelect2VS.java.selectAAE002
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectAAE002Stub.js"></script>
function selectAAE002(aac001,aaz127,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allselect2/SelectAAE002Action.do?method=selectAAE002',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

