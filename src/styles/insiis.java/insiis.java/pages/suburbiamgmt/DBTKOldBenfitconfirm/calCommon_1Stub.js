//ODA Generated JavaScript Stub for DBTKOldBenfitconfirmVS.java.calCommon_1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calCommon_1Stub.js"></script>
function calCommon_1(aac001,eae007,aic162t,aac013,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.aic162t = aic162t;
  ODA_TRANSMIT_OBJECT.aac013 = aac013;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/dbtkoldbenfitconfirm/CalCommon_1Action.do?method=calCommon_1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

